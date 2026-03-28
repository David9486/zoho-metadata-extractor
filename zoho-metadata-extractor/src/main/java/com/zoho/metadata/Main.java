package com.zoho.metadata;
import com.zoho.metadata.database.MetadataRepo;
import com.zoho.metadata.database.MetadataRepoImpl;
import org.json.JSONArray;
import org.json.JSONObject;


import com.zoho.metadata.api.zohoApiClient;

public class Main {
    public static void main(String[] args) {




                MetadataRepo repo = new MetadataRepoImpl();

                String response = zohoApiClient.getWorkSpaces();
                System.out.println("Workspace Response:");
                System.out.println(response);

                try {
                    JSONObject json = new JSONObject(response);
                    JSONObject data = json.getJSONObject("data");
                    JSONArray workspaces = data.getJSONArray("ownedWorkspaces");

                    for (int i = 0; i < workspaces.length(); i++) {
                        JSONObject ws = workspaces.getJSONObject(i);
                        String workspaceId = ws.getString("workspaceId");
                        String workspaceName = ws.getString("workspaceName");
                        String orgId = ws.getString("orgId");
                        String createdBy = ws.getString("createdBy");
                        String createdTime = ws.getString("createdTime");

                        //Save workspace
                        boolean wsSaved = repo.saveWorkspace(workspaceId, workspaceName, orgId, createdBy, createdTime);
                        System.out.println("Workspace saved: " + wsSaved);

                        //Fetch and save tables
                        String tableResponse = zohoApiClient.getTables(workspaceId);
                        JSONObject tableJson = new JSONObject(tableResponse);
                        JSONArray views = tableJson.getJSONObject("data").getJSONArray("views");

                        for (int j = 0; j < views.length(); j++) {
                            JSONObject tb = views.getJSONObject(j);
                            String tableId = tb.getString("viewId");
                            String tableName = tb.getString("viewName");
                            String viewType = tb.getString("viewType");

                            //Save table only if viewType is Table
                            if(viewType.equals("Table")){

                                boolean tableSaved = repo.saveTable(tableId, tableName, viewType, workspaceId);
                                System.out.println("  Table saved: " + tableSaved + " → " + tableName);

                                String columnResponse = zohoApiClient.getColumns(tableId);
                                JSONObject columnJson = new JSONObject(columnResponse);

                                if(columnJson.getString("status").equals("failure")){

                                    System.out.println("  Column API failed for: " + tableName);
                                    continue;

                                }

                                JSONObject colData = columnJson.getJSONObject("data");
                                JSONObject view = colData.getJSONObject("views");
                                JSONArray columns = view.getJSONArray("columns");

                                for(int k = 0; k < columns.length(); k++){

                                    JSONObject col = columns.getJSONObject(k);
                                    String columnId = col.getString("columnId");
                                    String columnName = col.getString("columnName");
                                    String dataType = col.getString("dataType");
                                    boolean colSaved = repo.saveColumn(columnId, columnName, dataType, tableId);
                                    System.out.println("    Column saved: " + colSaved + " → " + columnName + " (" + dataType + ")");

                                }

                                String formulaResponse = zohoApiClient.getFormulaColumns(workspaceId, tableId);
                                JSONObject formulaJson = new JSONObject(formulaResponse);

                                if(formulaJson.getString("status").equals("success")){

                                    JSONArray formulas = formulaJson.getJSONObject("data").getJSONArray("customFormulas");

                                    for(int k = 0; k < formulas.length(); k++){

                                        JSONObject formula = formulas.getJSONObject(k);
                                        String formulaId = formula.getString("columnId");
                                        String formulaName = formula.getString("columnName");
                                        String expression = formula.optString("expression", "");
                                        boolean saved = repo.saveFormulaField(formulaId, formulaName, "FORMULA_COLUMN", expression, tableId, workspaceId);
                                        System.out.println("    Formula Column saved: " + saved + " → " + formulaName);

                                    }
                                }

                                String aggResponse = zohoApiClient.getAggregateFormulas(workspaceId, tableId);
                                JSONObject aggJson = new JSONObject(aggResponse);

                                if(aggJson.getString("status").equals("success")){

                                    JSONArray aggFormulas = aggJson.getJSONObject("data").getJSONArray("aggregateFormulas");

                                    for(int k = 0; k < aggFormulas.length(); k++){

                                        JSONObject agg = aggFormulas.getJSONObject(k);
                                        String formulaId = agg.getString("formulaId");
                                        String formulaName = agg.getString("formulaName");
                                        String expression = agg.optString("expression", "");
                                        boolean saved = repo.saveFormulaField(formulaId, formulaName, "AGGREGATE_FORMULA", expression, tableId, workspaceId);
                                        System.out.println("    Aggregate Formula saved: " + saved + " → " + formulaName);

                                    }
                                }
                            }

                            //Fetch aggregate formulas
                            String aggResponse = zohoApiClient.getAggregateFormulas(workspaceId, tableId);
                            System.out.println("  Aggregate Formulas Raw Response:");
                            System.out.println(aggResponse);

                            JSONObject aggJson = new JSONObject(aggResponse);

                            if(aggJson.getString("status").equals("success")){

                                JSONArray aggFormulas = aggJson.getJSONObject("data").getJSONArray("aggregateFormulas");

                                for(int k = 0; k < aggFormulas.length(); k++){

                                    JSONObject agg = aggFormulas.getJSONObject(k);
                                    String formulaId = agg.getString("formulaId");
                                    String formulaName = agg.getString("formulaName");
                                    String expression = agg.optString("expression", "");
                                    boolean saved = repo.saveFormulaField(formulaId, formulaName, "AGGREGATE_FORMULA", expression, tableId, workspaceId);
                                    System.out.println("    Aggregate Formula saved: " + saved + " → " + formulaName);

                                }
                            }
                        }


                        String reportResponse = zohoApiClient.getReports(workspaceId);
                        JSONObject reportJson = new JSONObject(reportResponse);

                        if (reportJson.getString("status").equals("success")){

                            JSONArray reportViews = reportJson.getJSONObject("data").getJSONArray("views");

                            for (int j=0;j<reportViews.length();j++){

                                JSONObject rp = reportViews.getJSONObject(j);
                                String reportId = rp.getString("viewId");
                                String reportName = rp.getString("viewName");
                                String reportType = rp.getString("viewType");

                                // Save only non-Table, non-Dashboard views as reports
                                if (!reportType.equals("Table") && !reportType.equals("Dashboard")){

                                    boolean reportSaved = repo.saveReport(reportId, reportName, reportType, workspaceId);
                                    System.out.println("  Report saved: " + reportSaved + " → " + reportName);

                                }
                            }
                        }

                        //Fetch and save dashboards
                        String dashboardResponse = zohoApiClient.getDashboards();
                        JSONObject dashJson = new JSONObject(dashboardResponse);
                        JSONArray ownedDash = dashJson.getJSONObject("data").getJSONArray("ownedViews");

                        for (int j = 0; j < ownedDash.length(); j++) {
                            JSONObject dash = ownedDash.getJSONObject(j);
                            String dashId = dash.getString("viewId");
                            String dashName = dash.getString("viewName");

                            //Save dashboard
                            boolean dashSaved = repo.saveDashboard(dashId, dashName, workspaceId);
                            System.out.println("  Dashboard saved: " + dashSaved + " → " + dashName);
                        }

                        System.out.println("---------------------------------------------------------------");
                    }

                } catch (Exception e) {
                    e.printStackTrace();
                }




    }
}
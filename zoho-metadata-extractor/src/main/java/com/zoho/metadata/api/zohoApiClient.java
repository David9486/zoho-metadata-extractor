package com.zoho.metadata.api;

import com.zoho.metadata.AppConfig;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class zohoApiClient {

    private static final String ACCESS_TOKEN = AppConfig.get("ACCESS_TOKEN");
    private static final String ORG_ID = AppConfig.get("ORG_ID");

    public static String getWorkSpaces(){

        try {

            String getUrl = "https://analyticsapi.zoho.in/restapi/v2/workspaces";

            URL url = new URL(getUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + ACCESS_TOKEN);
            connection.setRequestProperty("ZANALYTICS-ORGID", ORG_ID);
            int statusCode = connection.getResponseCode();

            BufferedReader reader;
            if(statusCode>=400){

                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));

            }
            else {

                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            }

            String line;
            StringBuilder response = new StringBuilder();
            while((line = reader.readLine())!=null){

                response.append(line);

            }

            reader.close();
            return response.toString();

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        }

    }
    public static String getTables(String workspaceId){

        try{

            String getUrl = "https://analyticsapi.zoho.in/restapi/v2/workspaces/"
                                        + workspaceId + "/views";

            URL url = new URL(getUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + ACCESS_TOKEN);
            connection.setRequestProperty("ZANALYTICS-ORGID", ORG_ID);
            int statusCode = connection.getResponseCode();

            BufferedReader reader;
            if(statusCode>=400){

                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));

            }
            else {

                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            }

            StringBuilder response = new StringBuilder();
            String line;
            while((line=reader.readLine())!=null){

                response.append(line);

            }
            reader.close();
            return response.toString();


        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    public static String getColumns(String viewId) {
        try {
            //Correct endpoint from official docs — no workspaceId needed
            //Pass withInvolvedMetaInfo=true to get column details
            String config = java.net.URLEncoder.encode(
                    "{\"withInvolvedMetaInfo\":true}", "UTF-8"
            );
            String urlStr = "https://analyticsapi.zoho.in/restapi/v2/views/"
                    + viewId + "?CONFIG=" + config;

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + ACCESS_TOKEN);
            connection.setRequestProperty("ZANALYTICS-ORGID", ORG_ID);

            int statusCode = connection.getResponseCode();
            BufferedReader reader;
            if (statusCode >= 400) {
                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));
            } else {
                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            }

            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();
            return response.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public static String getReports(String workspaceId){
        try {

            String urlStr = "https://analyticsapi.zoho.in/restapi/v2/workspaces/"
                    + workspaceId + "/views";

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + ACCESS_TOKEN);
            connection.setRequestProperty("ZANALYTICS-ORGID", ORG_ID);

            int statusCode = connection.getResponseCode();
            BufferedReader reader;
            if(statusCode >= 400){

                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));

            }
            else{

                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            }
            StringBuilder response = new StringBuilder();
            String line;
            while((line = reader.readLine())!=null){

                response.append(line);

            }
            reader.close();
            return response.toString();

        }
        catch(Exception e){

            e.printStackTrace();
            return null;

        }

    }
    public static String getDashboards(){

        try{

            String urlStr = "https://analyticsapi.zoho.in/restapi/v2/dashboards";

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + ACCESS_TOKEN);
            connection.setRequestProperty("ZANALYTICS-ORGID", ORG_ID);

            int statusCode = connection.getResponseCode();
            BufferedReader reader;
            if(statusCode>=400){

                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));

            }
            else{

                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            }

            StringBuilder response = new StringBuilder();
            String line;
            while((line = reader.readLine())!=null){

                response.append(line);

            }
            reader.close();
            return response.toString();

        } catch (Exception e) {

            e.printStackTrace();
            return null;

        }

    }

    public static String getFormulaColumns(String workspaceId,String viewId){

        try{

            String urlStr = "https://analyticsapi.zoho.in/restapi/v2/workspaces/"
                    +workspaceId + "/views/" + viewId + "/customformulas";

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + ACCESS_TOKEN);
            connection.setRequestProperty("ZANALYTICS-ORGID", ORG_ID);

            int statusCode = connection.getResponseCode();
            BufferedReader reader;

            if(statusCode>=400){

                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));

            }
            else{

                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            }
            StringBuilder response = new StringBuilder();
            String line;

            while((line = reader.readLine()) != null) response.append(line);

            reader.close();
            return response.toString();

        } catch(Exception e){

            e.printStackTrace();
            return null;

        }
    }

    public static String getAggregateFormulas(String workspaceId,String viewId){
        try {

            String urlStr = "https://analyticsapi.zoho.in/restapi/v2/workspaces/"
                    +workspaceId + "/views/" + viewId + "/aggregateformulas";

            URL url = new URL(urlStr);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setRequestProperty("Authorization", "Zoho-oauthtoken " + ACCESS_TOKEN);
            connection.setRequestProperty("ZANALYTICS-ORGID", ORG_ID);

            int statusCode = connection.getResponseCode();
            BufferedReader reader;

            if(statusCode>=400){

                reader = new BufferedReader(new InputStreamReader(connection.getErrorStream()));

            }
            else{

                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            }
            StringBuilder response = new StringBuilder();
            String line;

            while((line = reader.readLine()) != null) response.append(line);
            reader.close();
            return response.toString();

        }
        catch (Exception e){

            e.printStackTrace();
            return null;

        }
    }

}

package com.zoho.metadata.database;

public interface MetadataRepo {

    boolean saveWorkspace(String workspaceId, String workspaceName, String orgId, String createdBy, String createdTime);

    boolean saveTable(String viewId, String viewName, String viewType, String workspaceId);

    boolean saveColumn(String columnId, String columnName, String dataType, String viewId);

    boolean saveReport(String viewId, String viewName, String viewType, String workspaceId);

    boolean saveDashboard(String viewId, String viewName, String workspaceId);

    boolean saveFormulaField(String formulaId, String formulaName, String formulaType, String expression, String viewId, String workspaceId);

}

package com.zoho.metadata.database;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MetadataRepoImpl implements MetadataRepo{

    @Override
    public boolean saveWorkspace(String workspaceId,String workspaceName,String orgId,String createdBy,String createdTime){

        String sql = "INSERT INTO workspaces (workspace_id, workspace_name, org_id, created_by, created_time) VALUES (?, ?, ?, ?, ?) ON CONFLICT (workspace_id) DO NOTHING";
        try(Connection connection = dbConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, workspaceId);
            preparedStatement.setString(2, workspaceName);
            preparedStatement.setString(3, orgId);
            preparedStatement.setString(4, createdBy);
            preparedStatement.setString(5, createdTime);
            preparedStatement.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean saveTable(String viewId,String viewName,String viewType,String workspaceId){

        String sql = "INSERT INTO tables (view_id, view_name, view_type, workspace_id) VALUES (?, ?, ?, ?) ON CONFLICT (view_id) DO NOTHING";
        try(Connection connection = dbConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, viewId);
            preparedStatement.setString(2, viewName);
            preparedStatement.setString(3, viewType);
            preparedStatement.setString(4, workspaceId);
            preparedStatement.executeUpdate();
            return true;

        }
        catch(Exception e){

            e.printStackTrace();
            return false;

        }
    }

    @Override
    public boolean saveColumn(String columnId,String columnName,String dataType,String viewId){

        String sql = "INSERT INTO columns (column_id,column_name,data_type,view_id) VALUES (?,?,?,?) ON CONFLICT (column_id) DO NOTHING";
        try(Connection connection = dbConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, columnId);
            preparedStatement.setString(2, columnName);
            preparedStatement.setString(3, dataType);
            preparedStatement.setString(4, viewId);
            preparedStatement.executeUpdate();
            return true;

        }
        catch(Exception e){

            e.printStackTrace();
            return false;

        }
    }

    @Override
    public boolean saveReport(String viewId,String viewName,String viewType,String workspaceId){

        String sql = "INSERT INTO reports (view_id,view_name,view_type,workspace_id) VALUES (?,?,?,?) ON CONFLICT (view_id) DO NOTHING";
        try(Connection connection = dbConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, viewId);
            preparedStatement.setString(2, viewName);
            preparedStatement.setString(3, viewType);
            preparedStatement.setString(4, workspaceId);
            preparedStatement.executeUpdate();
            return true;
        }
        catch(Exception e){

            e.printStackTrace();
            return false;

        }
    }
    @Override
    public boolean saveDashboard(String viewId,String viewName,String workspaceId) {

        String sql = "INSERT INTO dashboards (view_id,view_name,workspace_id) VALUES (?,?,?) ON CONFLICT (view_id) DO NOTHING";
        try(Connection connection = dbConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, viewId);
            preparedStatement.setString(2, viewName);
            preparedStatement.setString(3, workspaceId);
            preparedStatement.executeUpdate();
            return true;

        }
        catch(Exception e){

            e.printStackTrace();
            return false;

        }
    }

    @Override
    public boolean saveFormulaField(String formulaId,String formulaName,String formulaType,String expression,String viewId,String workspaceId){

        String sql = "INSERT INTO formula_fields (formula_id,formula_name,formula_type,expression,view_id,workspace_id) VALUES (?,?,?,?,?,?) ON CONFLICT (formula_id) DO NOTHING";
        try(Connection connection = dbConnection.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, formulaId);
            preparedStatement.setString(2, formulaName);
            preparedStatement.setString(3, formulaType);
            preparedStatement.setString(4, expression);
            preparedStatement.setString(5, viewId);
            preparedStatement.setString(6, workspaceId);
            preparedStatement.executeUpdate();
            return true;

        }
        catch(Exception e){

            e.printStackTrace();
            return false;

        }
    }

}

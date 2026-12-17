package se.chalmers.group7.viewport.workspace;

public interface WorkspaceListener {
  void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace);
}

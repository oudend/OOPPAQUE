package se.chalmers.group7.core.workspace;

public interface WorkspaceListener {
  void onWorkspaceChanged(Workspace oldWorkspace, Workspace newWorkspace);
}

package se.chalmers.group7.viewport.workspace;

import java.util.ArrayList;
import java.util.List;

public class WorkspaceManager {

  private Workspace workspace;

  private final List<WorkspaceListener> listeners = new ArrayList<>();

  public WorkspaceManager(Workspace initialWorkspace) {
    this.workspace = initialWorkspace;
  }

  public Workspace getWorkspace() {
    return workspace;
  }

  public void addListener(WorkspaceListener listener) {
    listeners.add(listener);
  }

  public void setWorkspace(Workspace newWorkspace) {
    if (newWorkspace == null) {
      throw new IllegalArgumentException("Workspace cannot be null");
    }

    Workspace oldWorkspace = this.workspace;
    this.workspace = newWorkspace;

    for (WorkspaceListener listener : listeners) {
      listener.onWorkspaceChanged(oldWorkspace, newWorkspace);
    }
  }
}

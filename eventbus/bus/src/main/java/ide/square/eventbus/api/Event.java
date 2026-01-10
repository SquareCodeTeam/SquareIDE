package ide.square.app.eventbus.api;

public abstract class Event implements ICancellableEvent {
    public boolean canceled = false;
    public boolean isCanceled;

    protected Event() {}

    @Override
    public boolean isCanceled() {
        return canceled;
    }

    @Override
    public void setCanceled(boolean canceled) {
        this.canceled = canceled;
    }
}
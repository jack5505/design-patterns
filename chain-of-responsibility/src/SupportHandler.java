public abstract class SupportHandler {
    private SupportHandler nextHandler;

    public SupportHandler setNext(SupportHandler handler) {
        this.nextHandler = handler;
        return handler;
    }

    public abstract boolean isHandled(Request request);

    public  void handle(Request request) {
        if (isHandled(request)) {
            proceeTicket(request);
        }
        else if(this.nextHandler != null){
            System.out.println("Forwarding request to the next handler... " +this.nextHandler.getHandlerName());
            this.nextHandler.handle(request);
        }
        else {
            System.out.println("❌ No one could handle the request: " + request.getDescription());
        }
    }

    public abstract void proceeTicket(Request request);

    public abstract String getHandlerName();
}

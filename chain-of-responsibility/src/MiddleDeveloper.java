public class MiddleDeveloper  extends SupportHandler{
    @Override
    public boolean isHandled(Request request) {
        return request.getLevel() == Request.Level.MEDIUM;
    }

    @Override
    public void proceeTicket(Request request) {
        System.out.println("✅ Middle Developer processed: " + request.getDescription());
        request.setResolved(true);
    }

    @Override
    public String getHandlerName() {
        return "Middle developer";
    }
}

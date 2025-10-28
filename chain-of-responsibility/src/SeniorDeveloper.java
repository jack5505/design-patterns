public class SeniorDeveloper extends SupportHandler{
    @Override
    public boolean isHandled(Request request) {
        return request.getLevel() == Request.Level.HIGH;
    }

    @Override
    public void proceeTicket(Request request) {
        System.out.println("✅ Senior Developer processed: " + request.getDescription());
        request.setResolved(true);
    }

    @Override
    public String getHandlerName() {
        return "Senior developer";
    }
}

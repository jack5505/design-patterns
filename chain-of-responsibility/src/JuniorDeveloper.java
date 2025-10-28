public class JuniorDeveloper  extends SupportHandler{
    @Override
    public boolean isHandled(Request request) {
        return request.getLevel() == Request.Level.LOW;
    }


    @Override
    public void proceeTicket(Request request) {
        System.out.println("✅ Junior Developer processed: " + request.getDescription());
    }

    @Override
    public String getHandlerName() {
        return "Junior developer";
    }
}

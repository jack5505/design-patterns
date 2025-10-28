import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Request> list = List.of(
                new Request("Fix minor bug", 100, Request.Level.LOW),
                new Request("Fix minor bug2", 100, Request.Level.LOW),
                new Request("Implement new feature", 1000, Request.Level.MEDIUM),
                new Request("Handle critical system failure", 10000, Request.Level.HIGH),
                new Request("Handle critical system failure3", 10000, Request.Level.HIGH),
                new Request("Unknown issue", 5000, null)
        );

        JuniorDeveloper junior = new JuniorDeveloper();
        MiddleDeveloper middle = new MiddleDeveloper();
        SeniorDeveloper seniorDeveloper = new SeniorDeveloper();
        junior.setNext(middle).setNext(seniorDeveloper);

        for(Request item: list){
            junior.handle(item);
            System.out.println(item.getResolved() ? "Resolved ✓" : "Not resolved ✗");
            System.out.println("-----");
        }
    }


}
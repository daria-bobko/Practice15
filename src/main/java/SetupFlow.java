public class SetupFlow {
    @Step(order = 1111)
    private void step2() {
        System.out.println("Step 1111");}
    @Step(order = 2222)
    private void step1() {
        System.out.println("Step 2222");}
    @Step(order = 3333)
    private  void step3() {
        System.out.println("Step 3333");
    }
}

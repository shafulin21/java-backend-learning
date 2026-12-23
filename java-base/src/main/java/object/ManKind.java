package object;

/**
 * ClassName: ManKind
 * Package: object
 * Description:
 *
 * @author ayp
 * @version 1.0
 * @since 2026/12/17 11:33
 */
public class ManKind {
    private int sex;
    private int salary;
    public ManKind() {}
    public ManKind(int sex,int salary) {
        this.sex=sex;
        this.salary=salary;
    }
    void manOrWoman() {
        if (sex==0){
            IO.println("man!");
        }else  {
            IO.println("woman!");
        }
    }
    void employed(){
        if(salary==0){
            IO.println("no job!");
        }else {
            IO.println("employed!");
        }
    }
    public void setSex(int sex){
        this.sex=sex;
    }
    public void setSalary(int salary){
        this.salary=salary;
    }

    public int getSex() {
        return sex;
    }
}

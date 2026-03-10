package SB_Package;

import PB_Package.PBClass;

public class SBClass extends PBClass {
    public static void main(String[] args) {
        SBClass sb = new SBClass();
        sb.sing();
        sb.write();
       // sb.run(); Run is default access modifier so that i can be access by the child class even its inherited.
        // sb.sleep(); unable to run as function is in Private modifier
    }
}

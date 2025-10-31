package Lesson_4_ISPrinciple.ProblematicCode;

public interface User {

    boolean canBuyProducts();

    boolean canModifyProducts();

    boolean canAddProducts();

    boolean canApproveProducts();

    void approveProduct();

}
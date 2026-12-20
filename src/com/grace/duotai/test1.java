package com.grace.duotai;

public class test1 {
    public static void main(String[] args) {
        A a = new A();
        B b = new B();
        //方法重写体现多态
        a.see(10,20);
        a.see(10,20,30);
        //方法重载体现多态
        a.say();
        b.say();
    }
}

class B{
    public void say(){
        System.out.println("B say();");
    }
}
class A extends B{

    public void see(int sum1,int sum2){
        int sum=sum1+sum2;
        System.out.println(sum);
    }
    public void see(int sum1,int sum2,int sum3){
        int sum=sum1+sum2+sum3;
        System.out.println(sum);
    }



    public void say(){
        System.out.println("A say();");
    }
}


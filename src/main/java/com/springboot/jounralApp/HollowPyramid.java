package com.springboot.jounralApp;

public class HollowPyramid {
    public static void main(String[] args) {
        int n=4;

//        for(int row=1; row<=n; row++)
//        {
//            for(int col=1; col<=n-row; col++)
//            {
//                System.out.print("  ");
//            }
//
//            if(row==1)
//            {
//                System.out.print("* ");
//            }
//            else{
//                System.out.print("* ");
//                for(int col=1; col<=2*row-3; col++)
//                {
//                    System.out.print("  ");
//                }
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//        for(int row=1; row<=(n-1); row++)
//        {
//            for(int col=1; col<=row; col++)
//            {
//                System.out.print("  ");
//            }
//
//            if(row==(n-1))
//            {
//                System.out.print("* ");
//            }
//            else{
//                System.out.print("* ");
//                for(int col=1; col<=2*(n-row)-3; col++)
//                {
//                    System.out.print("  ");
//                }
//                System.out.print("* ");
//            }
//            System.out.println();
//        }




        for(int row=1; row<=n; row++)
        {
            for(int col=1; col<=row-1; col++)
            {
                System.out.print("  ");
            }
            for(int col=1; col<=2*n-(2*row-1); col++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        for(int row=2; row<=n; row++)
        {
            for(int col=1; col<=n-row; col++){
                System.out.print("  ");
            }
            for(int col=1; col<=2*row-1; col++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}

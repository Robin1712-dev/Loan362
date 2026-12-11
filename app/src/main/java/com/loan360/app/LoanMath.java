package com.loan360.app;
public final class LoanMath {
 public static double emi(double p,double r,int n){return r==0?p/n:p*r/(-Math.expm1(-n*Math.log1p(r)));}
 public static double[] forecast(double p,double r,double pay){double i=0,total=0;int n=0;while(p>0.005&&n<12000){double in=p*r;if(pay<=in)return new double[]{Double.NaN,Double.NaN,-1};double a=Math.min(p+in,pay);p=Math.max(0,p+in-a);i+=in;total+=a;n++;}return new double[]{i,total,p>0.005?-1:n};}
 public static double[] apply(double p,double r,double amount,boolean extra){double in=extra?0:p*r;if(!Double.isFinite(amount)||amount<=0||amount+0.005<in||amount>p+in+0.005)throw new IllegalArgumentException("Invalid payment");return new double[]{Math.max(0,p+in-amount),amount,in};}
}

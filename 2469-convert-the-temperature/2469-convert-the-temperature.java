class Solution {
    public double[] convertTemperature(double c) {
    double k=0.0,f=0.0;
    k=c+273.15;
    f=c*1.80+32.00;
    return new double []{k,f};

    }
}
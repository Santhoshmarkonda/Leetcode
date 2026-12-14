class Solution {
    public boolean checkOverlap(int r, int xc, int yc, int x1, int y1, int x2, int y2) {
        double d = 0;
        if (xc < x1 || xc > x2)
            d += Math.min(Math.pow(x1 - xc, 2), Math.pow(x2 - xc, 2));
        if (yc < y1 || yc > y2)
            d += Math.min(Math.pow(y1 - yc, 2), Math.pow(y2 - yc, 2));
        return d <= r * r;
    }
}
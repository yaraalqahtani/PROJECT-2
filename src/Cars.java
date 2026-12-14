public class Cars {
    protected String code;
    protected int  maximumCapacity;
    protected Routes route;

    public Cars() {

    }

    public Cars(String code, int maximumCapacity, Routes route) {
        this.code = code;
        this.maximumCapacity = maximumCapacity;
        this.route = route;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setMaximumCapacity(int maximumCapacity) {
        this.maximumCapacity = maximumCapacity;
    }

    public void setRoute(Routes route) {
        this.route = route;
    }

    public String getCode() {
        return code;
    }

    public int getMaximumCapacity() {
        return maximumCapacity;
    }

    public Routes getRoute() {
        return route;
    }
}

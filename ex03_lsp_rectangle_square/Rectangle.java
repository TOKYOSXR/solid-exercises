public class Rectangle implements shape {
    private Size size;

    public Rectangle(int width, int heigth){
        this.size = new Size(width, heigth);
    }

    public void setWidth(int width){
        this.size = new Size(width, this.size.getHeigth());
    }

    public void setHeight(int heigth){
        this.size = new Size(this.size.getWidth(), heigth);
    }

    public int getWidth(){
        return size.getWidth();
    }

    public int getHeigth(){
        return size.getHeigth();
    }

    public int area(){
        return size.getWidth() * size.getHeigth();
    }
}

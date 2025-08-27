
import java.util.Random;
import java.util.ArrayList;



public class RandomSelector(t) {

private ArrayList<t> list = new ArrayList<t>(); 


public T selectNext() throws IndexOutOfBoundsException {
    if(getElements().size() == 0)
        throw new IndexOutOfBoundsException();// tira la excepcion si esta vacia
        
    int randomInt = rnd.nextInt(getElements().size());
    return getElements().get(randomInt);
}

public int size() {
    return list.size();
}
public void add(t item) {
    list.add(item);
}


}

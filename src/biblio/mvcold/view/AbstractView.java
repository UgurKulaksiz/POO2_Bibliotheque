package biblio.mvcold.view;

import biblio.mvcold.controller.Controller;
import biblio.mvcold.observer.Observer;

import java.util.Comparator;
import java.util.List;

public abstract class AbstractView<T> implements Observer {
    protected Controller<T> controller;
    protected List<T> list;

    public void setController(Controller<T> controller) {
        this.controller = controller;
    }

    public abstract void menu();

    public abstract void affList(List la);

    public List<T> getAll(Comparator<T> cmp){
        list.sort(cmp);

        return list;
    }
    @Override
    public void update(List list) {
        this.list = list;
        affList(list);
    }
}

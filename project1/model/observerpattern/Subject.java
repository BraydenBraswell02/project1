package project1.model.observerpattern;

public interface Subject {

  public void addObserver(DirectionObserver o);
  public void removeObserver(DirectionObserver o);
  public void notifyObserver(DirectionEvent e);
}
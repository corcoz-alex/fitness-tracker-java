package filters;

import domain.Identifiable;

public interface IFilter<T extends Identifiable>{
    boolean accept(T element);
}

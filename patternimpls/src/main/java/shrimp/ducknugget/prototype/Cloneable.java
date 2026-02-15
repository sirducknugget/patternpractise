package shrimp.ducknugget.prototype;

/**
 * Prototype interface
 *
 * @param <T> protoTYPE (get it?)
 */
public interface Cloneable<T> {

    T clone() throws CloneNotSupportedException;
}

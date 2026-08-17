package one.digitalinnovation.gof;

public class teste {

	public static void main(String[] args) {
		SingletonLazy  lazy = SingletonLazy.getinstancia();
		System.out.println(lazy);
		lazy = SingletonLazy.getinstancia();
		System.out.println(lazy);
		
		SingletonLazyHolder  lazyHolder = SingletonLazyHolder.getinstancia();
		System.out.println(lazyHolder);
		lazyHolder = SingletonLazyHolder.getinstancia();
		System.out.println(lazyHolder);
	}

}

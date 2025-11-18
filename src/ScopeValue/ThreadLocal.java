private static final ThreadLocal<String> threadLocal = new ThreadLocal<>();


void main() {

    final int numThreads=5;
    try(var service=Executors.newFixedThreadPool(numThreads)){
        for(int i=0;i<numThreads;i++){
            service.submit(() ->{
                threadLocal.set(Thread.currentThread().getName());
                System.out.println(threadLocal.get());
            });



        }
    }
}

private static final ScopedValue<String> scopedValue = ScopedValue.newInstance();
void main() {

    final int numThreads=5;
    try(var service=Executors.newFixedThreadPool(numThreads)){
        for(int i=0;i<numThreads;i++){
            service.submit(() ->{
               ScopedValue.where(scopedValue,Thread.currentThread().getName()).run(()->{
                   System.out.println(scopedValue.get());
                   process();

               } );
            });



        }
    }
}

void process() {

    System.out.println("inside process::"+scopedValue.get());

    //rebinding
    ScopedValue.where(scopedValue,"Inner block").run(()->{

        System.out.println(scopedValue.get());
    });
}
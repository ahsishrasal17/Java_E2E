package org.ashish.learning.Exception_and_Generics.Generics;

import java.util.HashMap;
import java.util.Map;

public class BoundedRepoDemo {

    interface BankingEntity {
        int getId();
        void setId(int id);
    }

    static class Account implements BankingEntity{
        private int id;

        Account(int id){
            this.id= id;
        }

        public void setId(int id){
            this.id = id;
        }

        public int getId(){
            return id;
        }
    }

    static class BankingRepository<T extends BankingEntity>{
        private final Map<Integer, T> store = new HashMap<>();

        public void save(T entity){
            store.put(entity.getId(), entity);
        }

        public int count(){
            return store.size();
        }
    }

    static void main() {
        BankingRepository<Account> repo = new BankingRepository<>();
        repo.save(new Account(7));
        repo.save(new Account(8));
        System.out.println("Saved: " + repo.count());

        //BankingRepository<String> bad = new BankingRepository<String>();  -   Compile Error and dosen't fit into bound (T extends BankingEntity)
        //BankingRepository<Random> bad2 = new BankingRepository<Random>(); -   Compile Error and dosen't fit into bound (T extends BankingEntity)

    }



}

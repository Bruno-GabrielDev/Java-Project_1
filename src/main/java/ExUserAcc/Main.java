    package ExUserAcc;

    public class Main {
        public static void main(String[] args) {
            UserAccount user1 = new UserAccount("joao@email.com", "João");
            UserAccount user2 = new UserAccount("maria@email.com", "Maria");
            UserAccount user3 = new UserAccount("pedro@email.com", "Pedro");

            user1.acceptFollower(user2);
            user1.acceptFollower(user3);
            user2.acceptFollower(user1);
            user3.acceptFollower(user2);

            user1.publish("Nunca desista dos seus sonhos!");
            user2.publish("Cada dia é uma nova oportunidade!");
            user3.publish("A perseverança é a chave do sucesso!");
            user1.publish("Acredite em você mesmo e tudo será possível!");

            System.out.println(user1.showTimeline());
            System.out.println(user2.showTimeline());

            user2.clapPost(0);
            user2.clapPost(0);
            user3.booPost(1);

            System.out.println("\nApós interações:");
            System.out.println(user1.showMyPosts());

            user1.delete(0);

            System.out.println("\nApós remoção de post:");
            System.out.println(user2.showTimeline());

            user1.blockFollower(user3);

            System.out.println("\nApós bloqueio:");
            System.out.println(user1.showMyFollowers());

            System.out.println("\nTestando timeline cheia:");
            for (int i = 0; i < 12; i++) {
                user2.publish("Post " + i + " para teste de timeline cheia");
            }
            System.out.println(user1.showTimeline());
        }
    }
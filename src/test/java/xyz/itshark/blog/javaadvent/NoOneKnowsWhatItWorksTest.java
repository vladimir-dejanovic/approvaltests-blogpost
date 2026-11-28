package xyz.itshark.blog.javaadvent;

import org.approvaltests.Approvals;
import org.junit.jupiter.api.Test;

public class NoOneKnowsWhatItWorksTest {

    @Test
    public void testDoMagic() {
        NoOneKnowsWhatItWorks magic = new NoOneKnowsWhatItWorks();
        Approvals.verify(magic.doMagic(1,2)+ "\n" + magic.doMagic(1,0));

    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionSpendProfileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"isDefault\":true" + "," + "\"name\":\"x\""
            + "," + "\"sharedCap\":1.5" + "," + "\"sharedCapEnabled\":true" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionSpendProfileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.isDefault());
        values.add(selector.name());
        values.add(selector.sharedCap());
        values.add(selector.sharedCapEnabled());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionSpendProfileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionSpendProfileSelectorImpl::new,
                GitLabSubscriptionSpendProfileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", 1.5, true);
    }
}

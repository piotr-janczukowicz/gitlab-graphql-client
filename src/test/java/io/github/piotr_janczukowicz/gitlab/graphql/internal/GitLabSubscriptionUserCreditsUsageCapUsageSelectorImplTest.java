package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionUserCreditsUsageCapUsageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"creditsUsed\":1.5" + "," + "\"limit\":1.5" + "}";

    private static List<Object> readWithArguments(
            final GitLabSubscriptionUserCreditsUsageCapUsageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.creditsUsed());
        values.add(selector.limit());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUserCreditsUsageCapUsageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUserCreditsUsageCapUsageSelectorImpl::new,
                GitLabSubscriptionUserCreditsUsageCapUsageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5);
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubscriptionUsageBlockedCapType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubscriptionUsageBlockedStatusSelectorImplTest {

    private static final String RESPONSE = "{" + "\"blocked\":true" + "," + "\"capType\":\"FLAT_USER_CAP\"" + "}";

    private static List<Object> readWithArguments(final GitLabSubscriptionUsageBlockedStatusSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blocked());
        values.add(selector.capType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubscriptionUsageBlockedStatusSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSubscriptionUsageBlockedStatusSelectorImpl::new,
                GitLabSubscriptionUsageBlockedStatusSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, GitLabSubscriptionUsageBlockedCapType.FLAT_USER_CAP);
    }
}

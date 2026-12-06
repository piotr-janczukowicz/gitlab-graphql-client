package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTrialUsageUserUsageSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTrialUsageUserSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"usage\":{\"creditsUsed\": 1.5}" + "," + "\"username\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabTrialUsageUserSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.usage(GitLabTrialUsageUserUsageSelector::creditsUsed));
        values.add(selector.username());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTrialUsageUserSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTrialUsageUserSelectorImpl::new,
                GitLabTrialUsageUserSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", 1.5, "x");
    }
}

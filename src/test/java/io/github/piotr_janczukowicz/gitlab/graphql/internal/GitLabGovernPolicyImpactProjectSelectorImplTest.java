package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernPolicyImpactProjectSelectorImplTest {

    private static final String RESPONSE = "{" + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabGovernPolicyImpactProjectSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernPolicyImpactProjectSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGovernPolicyImpactProjectSelectorImpl::new,
                GitLabGovernPolicyImpactProjectSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x");
    }
}

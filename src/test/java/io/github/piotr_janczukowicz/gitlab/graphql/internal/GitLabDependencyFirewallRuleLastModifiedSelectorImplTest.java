package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyFirewallRuleLastModifiedSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"at\":\"2024-05-01T10:15:30Z\"" + "," + "\"by\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyFirewallRuleLastModifiedSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.at());
        values.add(selector.by(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyFirewallRuleLastModifiedSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyFirewallRuleLastModifiedSelectorImpl::new,
                GitLabDependencyFirewallRuleLastModifiedSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), true);
    }
}

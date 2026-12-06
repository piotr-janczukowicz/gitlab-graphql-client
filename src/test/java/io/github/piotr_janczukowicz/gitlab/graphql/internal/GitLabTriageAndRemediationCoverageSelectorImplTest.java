package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTriageAndRemediationCapabilitySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabTriageAndRemediationCoverageSelectorImplTest {

    private static final String RESPONSE = "{" + "\"capabilities\":[{\"enabled\": true}]" + "}";

    private static List<Object> readWithArguments(final GitLabTriageAndRemediationCoverageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.capabilities(GitLabTriageAndRemediationCapabilitySelector::enabled));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabTriageAndRemediationCoverageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabTriageAndRemediationCoverageSelectorImpl::new,
                GitLabTriageAndRemediationCoverageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of(true));
    }
}

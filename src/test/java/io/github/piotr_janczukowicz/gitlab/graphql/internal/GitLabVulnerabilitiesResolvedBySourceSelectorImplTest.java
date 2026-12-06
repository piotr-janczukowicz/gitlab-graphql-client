package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityResolutionSource;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabVulnerabilitiesResolvedBySourceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"source\":\"AI\"" + "}";

    private static List<Object> readWithArguments(final GitLabVulnerabilitiesResolvedBySourceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.source());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabVulnerabilitiesResolvedBySourceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabVulnerabilitiesResolvedBySourceSelectorImpl::new,
                GitLabVulnerabilitiesResolvedBySourceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, GitLabVulnerabilityResolutionSource.AI);
    }
}

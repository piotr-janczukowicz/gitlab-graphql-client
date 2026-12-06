package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenTargetUpstreamSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"cacheValidityHours\":1" + "," + "\"__typename\":\"MavenLocalUpstream\"" + "}";

    private static List<Object> readWithArguments(final GitLabMavenTargetUpstreamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabMavenLocalUpstreamSelector.class, GitLabMavenLocalUpstreamSelector::cacheValidityHours));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenTargetUpstreamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenTargetUpstreamSelectorImpl::new,
                GitLabMavenTargetUpstreamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1);
    }
}

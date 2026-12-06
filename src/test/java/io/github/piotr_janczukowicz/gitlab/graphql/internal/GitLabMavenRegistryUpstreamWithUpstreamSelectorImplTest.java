package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenLocalUpstreamSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMavenRegistryUpstreamWithUpstreamSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"position\":1" + ","
            + "\"targetUpstream\":{\"__typename\": \"MavenLocalUpstream\", \"cacheValidityHours\": 1}" + ","
            + "\"upstream\":{\"cacheValidityHours\": 1}" + "}";

    private static List<Object> readWithArguments(final GitLabMavenRegistryUpstreamWithUpstreamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.position());
        values.add(selector.targetUpstream(child -> child.on(
                GitLabMavenLocalUpstreamSelector.class, GitLabMavenLocalUpstreamSelector::cacheValidityHours)));
        values.add(selector.upstream(GitLabMavenUpstreamSelector::cacheValidityHours));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMavenRegistryUpstreamWithUpstreamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMavenRegistryUpstreamWithUpstreamSelectorImpl::new,
                GitLabMavenRegistryUpstreamWithUpstreamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, 1, 1);
    }
}

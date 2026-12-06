package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRegistryUpstreamWithUpstreamSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"position\":1" + "," + "\"upstream\":{\"cacheValidityHours\": 1}" + "}";

    private static List<Object> readWithArguments(
            final GitLabContainerRegistryUpstreamWithUpstreamSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.position());
        values.add(selector.upstream(GitLabContainerUpstreamSelector::cacheValidityHours));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRegistryUpstreamWithUpstreamSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRegistryUpstreamWithUpstreamSelectorImpl::new,
                GitLabContainerRegistryUpstreamWithUpstreamSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, 1);
    }
}

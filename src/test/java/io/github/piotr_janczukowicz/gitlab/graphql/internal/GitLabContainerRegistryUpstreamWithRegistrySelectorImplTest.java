package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistrySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRegistryUpstreamWithRegistrySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"position\":1" + "," + "\"registry\":{\"description\": \"x\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabContainerRegistryUpstreamWithRegistrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.position());
        values.add(selector.registry(GitLabContainerRegistrySelector::description));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRegistryUpstreamWithRegistrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRegistryUpstreamWithRegistrySelectorImpl::new,
                GitLabContainerRegistryUpstreamWithRegistrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, "x");
    }
}

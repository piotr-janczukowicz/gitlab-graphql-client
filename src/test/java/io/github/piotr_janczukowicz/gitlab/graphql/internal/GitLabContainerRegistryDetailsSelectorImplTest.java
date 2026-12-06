package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryUpstreamWithUpstreamSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRegistryDetailsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"registryUpstreams\":[{\"id\": \"x\"}]" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRegistryDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.registryUpstreams(GitLabContainerRegistryUpstreamWithUpstreamSelector::id));
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRegistryDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRegistryDetailsSelectorImpl::new,
                GitLabContainerRegistryDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", List.of("x"), Instant.parse("2024-05-01T10:15:30Z"));
    }
}

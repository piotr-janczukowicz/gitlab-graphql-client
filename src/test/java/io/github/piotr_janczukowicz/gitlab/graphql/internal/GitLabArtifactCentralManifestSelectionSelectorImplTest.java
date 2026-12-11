package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralManifestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralManifestSelectionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"hasMore\":true" + "," + "\"nodes\":[{\"architecture\": \"x\"}]" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralManifestSelectionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.hasMore());
        values.add(selector.nodes(GitLabArtifactCentralManifestSelector::architecture));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralManifestSelectionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralManifestSelectionSelectorImpl::new,
                GitLabArtifactCentralManifestSelectionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, List.of("x"));
    }
}

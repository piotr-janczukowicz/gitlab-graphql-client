package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryMavenPackageDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryPackageDetailsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"artifactId\":\"x\"" + "," + "\"__typename\":\"ArtifactRegistryMavenPackageDetails\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactRegistryPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabArtifactRegistryMavenPackageDetailsSelector.class,
                GitLabArtifactRegistryMavenPackageDetailsSelector::artifactId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryPackageDetailsSelectorImpl::new,
                GitLabArtifactRegistryPackageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}

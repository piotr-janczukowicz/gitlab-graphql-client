package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralDebianPackageDetailsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralPackageDetailsSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"__typename\":\"ArtifactCentralDebianPackageDetails\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralPackageDetailsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitLabArtifactCentralDebianPackageDetailsSelector.class,
                GitLabArtifactCentralDebianPackageDetailsSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralPackageDetailsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralPackageDetailsSelectorImpl::new,
                GitLabArtifactCentralPackageDetailsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}

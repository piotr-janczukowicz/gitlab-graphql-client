package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralManifestAnnotationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"key\":\"x\"" + "," + "\"value\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralManifestAnnotationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.key());
        values.add(selector.value());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralManifestAnnotationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralManifestAnnotationSelectorImpl::new,
                GitLabArtifactCentralManifestAnnotationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralManifestPlatformSelectorImplTest {

    private static final String RESPONSE = "{" + "\"architecture\":\"x\"" + "," + "\"digest\":\"x\"" + ","
            + "\"os\":\"x\"" + "," + "\"osVariant\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralManifestPlatformSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.architecture());
        values.add(selector.digest());
        values.add(selector.os());
        values.add(selector.osVariant());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralManifestPlatformSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralManifestPlatformSelectorImpl::new,
                GitLabArtifactCentralManifestPlatformSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}

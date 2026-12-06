package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRepositoryImagePlatformSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRepositoryImageManifestSelectorImplTest {

    private static final String RESPONSE = "{" + "\"digest\":\"x\"" + "," + "\"mediaType\":\"x\"" + ","
            + "\"platform\":{\"architecture\": \"x\"}" + "," + "\"size\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerRepositoryImageManifestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.digest());
        values.add(selector.mediaType());
        values.add(selector.platform(GitLabContainerRepositoryImagePlatformSelector::architecture));
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRepositoryImageManifestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRepositoryImageManifestSelectorImpl::new,
                GitLabContainerRepositoryImageManifestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", BigInteger.ONE);
    }
}

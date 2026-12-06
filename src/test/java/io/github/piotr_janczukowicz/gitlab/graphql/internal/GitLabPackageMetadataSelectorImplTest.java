package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComposerMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"targetSha\":\"x\"" + "," + "\"__typename\":\"ComposerMetadata\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(GitLabComposerMetadataSelector.class, GitLabComposerMetadataSelector::targetSha));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageMetadataSelectorImpl::new,
                GitLabPackageMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}

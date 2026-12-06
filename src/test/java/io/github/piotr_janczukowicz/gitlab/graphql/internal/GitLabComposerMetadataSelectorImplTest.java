package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageComposerJsonTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabComposerMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"composerJson\":{\"license\": \"x\"}" + "," + "\"targetSha\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabComposerMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.composerJson(GitLabPackageComposerJsonTypeSelector::license));
        values.add(selector.targetSha());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabComposerMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabComposerMetadataSelectorImpl::new,
                GitLabComposerMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabJobPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"cancelBuild\":true" + "," + "\"readBuild\":true" + ","
            + "\"readJobArtifacts\":true" + "," + "\"updateBuild\":true" + "}";

    private static List<Object> readWithArguments(final GitLabJobPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.cancelBuild());
        values.add(selector.readBuild());
        values.add(selector.readJobArtifacts());
        values.add(selector.updateBuild());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabJobPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabJobPermissionsSelectorImpl::new,
                GitLabJobPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiApplicationSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"keepLatestArtifact\":true" + "}";

    private static List<Object> readWithArguments(final GitLabCiApplicationSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.keepLatestArtifact());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiApplicationSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiApplicationSettingsSelectorImpl::new,
                GitLabCiApplicationSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}

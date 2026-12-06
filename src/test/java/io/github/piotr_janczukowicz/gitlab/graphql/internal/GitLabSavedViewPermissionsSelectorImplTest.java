package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSavedViewPermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"deleteSavedView\":true" + "," + "\"readSavedView\":true" + ","
            + "\"updateSavedView\":true" + "," + "\"updateSavedViewVisibility\":true" + "}";

    private static List<Object> readWithArguments(final GitLabSavedViewPermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.deleteSavedView());
        values.add(selector.readSavedView());
        values.add(selector.updateSavedView());
        values.add(selector.updateSavedViewVisibility());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSavedViewPermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSavedViewPermissionsSelectorImpl::new,
                GitLabSavedViewPermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, true);
    }
}

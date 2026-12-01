/*
 * Copyright (c) 2002-2021, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.plugins.workflow.modules.unittree.service.task;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.List;

import org.junit.jupiter.api.Test;

import fr.paris.lutece.plugins.workflow.modules.unittree.business.assignment.task.config.TaskUnitAssignmentConfig;
import fr.paris.lutece.test.LuteceTestCase;
import fr.paris.lutece.test.mocks.MockHttpServletRequest;

/**
 * The manual assignment uses only a unit selection of the configuration of its task, the ones its form offers
 */
public class TaskUnitAssignmentManualSelectionTest extends LuteceTestCase
{
    private static final String PARAMETER_UNIT_SELECTION_ID = "task_unit_assignment_selection_id";

    private static TaskUnitAssignmentManual taskWithSelections( List<String> listSelections )
    {
        TaskUnitAssignmentConfig config = new TaskUnitAssignmentConfig( );
        config.setUnitSelections( listSelections );

        return new TaskUnitAssignmentManual( )
        {
            @Override
            protected TaskUnitAssignmentConfig getConfig( )
            {
                return config;
            }
        };
    }

    @Test
    public void testSelectionOfTheConfigurationUsed( )
    {
        MockHttpServletRequest request = new MockHttpServletRequest( );
        request.addParameter( PARAMETER_UNIT_SELECTION_ID, "UnitSelectionParent" );

        assertEquals( "UnitSelectionParent", taskWithSelections( List.of( "UnitSelectionParent" ) ).fetchUnitSelection( request ).getId( ) );
    }

    @Test
    public void testSelectionOutOfTheConfigurationRefused( )
    {
        MockHttpServletRequest request = new MockHttpServletRequest( );
        request.addParameter( PARAMETER_UNIT_SELECTION_ID, "UnitSelectionFromAll" );

        assertNull( taskWithSelections( List.of( "UnitSelectionParent" ) ).fetchUnitSelection( request ) );
        assertNull( taskWithSelections( List.of( "UnitSelectionParent" ) ).fetchUnitSelection( new MockHttpServletRequest( ) ) );
    }
}
